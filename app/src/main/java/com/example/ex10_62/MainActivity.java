package com.example.ex10_62;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
public class MainActivity extends AppCompatActivity {

    ListView listViewNews;
    ArrayList<String> headlines = new ArrayList<>();
    ArrayList<String> links = new ArrayList<>();
    ArrayAdapter<String> adapter;

    // RSS Feed URL (BBC News)
    String rssUrl = "https://feeds.bbci.co.uk/news/rss.xml";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listViewNews = findViewById(R.id.listViewNews);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, headlines);
        listViewNews.setAdapter(adapter);

        // Fetch RSS
        new FetchRSS().execute();

        // On click open webview
        listViewNews.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(MainActivity.this, com.example.ex10.WebViewActivity.class);
            intent.putExtra("url", links.get(position));
            startActivity(intent);
        });
    }

    class FetchRSS extends AsyncTask<Void, Void, Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                URL url = new URL(rssUrl);
                InputStream inputStream = url.openConnection().getInputStream();

                DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                DocumentBuilder builder = factory.newDocumentBuilder();
                Document doc = builder.parse(inputStream);
                doc.getDocumentElement().normalize();

                NodeList nodeList = doc.getElementsByTagName("item");

                for (int i = 0; i < nodeList.getLength(); i++) {
                    Element element = (Element) nodeList.item(i);

                    String title = element.getElementsByTagName("title").item(0).getTextContent();
                    String link = element.getElementsByTagName("link").item(0).getTextContent();

                    headlines.add(title);
                    links.add(link);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void unused) {
            super.onPostExecute(unused);

            if (headlines.size() == 0) {
                Toast.makeText(MainActivity.this, "Failed to Load News", Toast.LENGTH_SHORT).show();
            } else {
                adapter.notifyDataSetChanged();
                Toast.makeText(MainActivity.this, "News Loaded Successfully", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
