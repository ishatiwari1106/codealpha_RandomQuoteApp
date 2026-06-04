package com.example.randomquoteapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

public class MainActivity extends AppCompatActivity {

    TextView quoteText, authorText;
    Button newQuoteBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        quoteText = findViewById(R.id.quoteText);
        authorText = findViewById(R.id.authorText);
        newQuoteBtn = findViewById(R.id.newQuoteBtn);

        // First quote loads automatically
        getRandomQuote();

        // Button click
        newQuoteBtn.setOnClickListener(v -> {
            getRandomQuote();
        });
    }

    private void getRandomQuote() {

        // Switched to a more reliable API (DummyJSON) as quotable.io is currently experiencing issues
        String url = "https://dummyjson.com/quotes/random";

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request =
                new JsonObjectRequest(
                        Request.Method.GET,
                        url,
                        null,

                        response -> {

                            try {

                                // Updated keys to match DummyJSON response: "quote" and "author"
                                String quote =
                                        response.getString("quote");

                                String author =
                                        response.getString("author");

                                quoteText.setText(quote);

                                authorText.setText("- " + author);

                            } catch (Exception e) {
                                e.printStackTrace();
                                quoteText.setText("Error parsing quote");
                            }
                        },

                        error -> {
                            error.printStackTrace();
                            quoteText.setText("Network error: " + (error.getMessage() != null ? error.getMessage() : "Unknown"));
                            authorText.setText("");
                        });

        queue.add(request);
    }
}