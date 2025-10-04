 package com.example.dealwithapi;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    LinearLayout adContainerView;
    AdView adView;
    ProgressBar progressBar;
    TextView textView;

    ListView listView;
    Myadapter myadapter;

    ArrayList<info> infos = new ArrayList<>();

    public static boolean SHOW_AD = false;

    // ✅ Test Banner Ad ID
    private static final String BANNER_AD_UNIT_ID = "ca-app-pub-3940256099942544/6300978111";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ✅ AdMob initialize
        MobileAds.initialize(this, initializationStatus -> {});

        // UI Bind
        progressBar = findViewById(R.id.progressBar);
        textView = findViewById(R.id.txt);
        adContainerView = findViewById(R.id.adContainerView);
        listView = findViewById(R.id.list_item);

        infos = new ArrayList<>();
        myadapter = new Myadapter(this, infos);
        listView.setAdapter(myadapter);

        // ✅ API Call using Volley
        RequestQueue requestQueue = Volley.newRequestQueue(this);
        String url = "https://bishalmd5309.website/app/info.json";

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String s) {
                        Log.d("API_RESPONSE", s);

                        try {
                            JSONArray jsonArray = new JSONArray(s);

                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject jsonObject = jsonArray.getJSONObject(i);

                                String name = jsonObject.optString("name", "N/A");
                                String email = jsonObject.optString("email", "N/A");
                                String phone = jsonObject.optString("phone", "N/A");
                                infos.add(new info(name, email, phone));
                            }

                            myadapter.notifyDataSetChanged();
                            progressBar.setVisibility(View.GONE);
                            textView.setText("Data Loaded");

                        } catch (JSONException e) {
                            progressBar.setVisibility(View.GONE);
                            textView.setText("JSON Parse Error");
                            e.printStackTrace();
                        }

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError volleyError) {
                        progressBar.setVisibility(View.GONE);
                        textView.setText("That does not work");
                        Log.e("API_ERROR", volleyError.toString());
                    }
                });

        requestQueue.add(stringRequest);
    }

    private void loadBannerAd() {
        adView = new AdView(this);
        adView.setAdUnitId(BANNER_AD_UNIT_ID);
        adView.setAdSize(AdSize.BANNER);

        adContainerView.removeAllViews();
        adContainerView.addView(adView);

        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
    }
}