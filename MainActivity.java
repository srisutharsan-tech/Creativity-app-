package com.creativityinstitute.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final String HOME = "https://srisutharsan-tech.github.io/creativity-institute/";
    private static final String ABOUT_JOBS = HOME + "a.html";
    private static final String CHESS = HOME + "S.html";

    private final int bg = Color.rgb(11, 20, 34);
    private final int panel = Color.rgb(25, 42, 62);
    private final int accent = Color.rgb(53, 214, 192);
    private WebView webView;
    private FrameLayout root;
    private LinearLayout appShell;
    private boolean showingWeb = false;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        showDashboard();
    }

    private GradientDrawable rounded(int color, int radiusDp) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radiusDp * getResources().getDisplayMetrics().density);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private Button actionButton(String label, Runnable action) {
        Button b = new Button(this);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextColor(Color.WHITE);
        b.setBackground(rounded(panel, 16));
        b.setPadding(18, 14, 18, 14);
        b.setOnClickListener(v -> action.run());
        return b;
    }

    private void showDashboard() {
        showingWeb = false;
        root = new FrameLayout(this);
        root.setBackgroundColor(bg);
        ScrollView scroll = new ScrollView(this);
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(20), dp(24), dp(20), dp(28));
        scroll.addView(content);
        root.addView(scroll);

        TextView eyebrow = text("LEARN  •  CREATE  •  INNOVATE", 12, accent, true);
        content.addView(eyebrow);
        TextView title = text("Creativity Institute", 28, Color.WHITE, true);
        LinearLayout.LayoutParams titleLp = new LinearLayout.LayoutParams(-1, -2);
        titleLp.topMargin = dp(8);
        content.addView(title, titleLp);
        TextView intro = text("Explore ideas, build skills and discover something new.", 15,
                Color.rgb(184, 199, 216), false);
        LinearLayout.LayoutParams introLp = new LinearLayout.LayoutParams(-1, -2);
        introLp.topMargin = dp(6);
        content.addView(intro, introLp);

        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(dp(18), dp(18), dp(18), dp(18));
        hero.setBackground(rounded(Color.rgb(31, 61, 83), 22));
        LinearLayout.LayoutParams heroLp = new LinearLayout.LayoutParams(-1, -2);
        heroLp.topMargin = dp(22);
        content.addView(hero, heroLp);
        hero.addView(text("Your creativity starts here", 20, Color.WHITE, true));
        TextView heroSub = text("Continue to the live Creativity Institute website.", 14,
                Color.rgb(213, 228, 239), false);
        LinearLayout.LayoutParams hs = new LinearLayout.LayoutParams(-1, -2);
        hs.topMargin = dp(6);
        hero.addView(heroSub, hs);
        Button open = actionButton("Open website  →", () -> openWebsite(HOME));
        LinearLayout.LayoutParams op = new LinearLayout.LayoutParams(-1, -2);
        op.topMargin = dp(14);
        hero.addView(open, op);

        TextView section = text("EXPLORE", 13, accent, true);
        LinearLayout.LayoutParams sectionLp = new LinearLayout.LayoutParams(-1, -2);
        sectionLp.topMargin = dp(26);
        content.addView(section, sectionLp);

        addFeature(content, "♟   Chess Academy", "Open the existing chess experience", () -> openWebsite(CHESS));
        addFeature(content, "✦   Creativity AI", "Visit the AI tools on the website", () -> openWebsite(HOME));
        addFeature(content, "▤   Learning Tools", "Explore learning resources", () -> openWebsite(HOME));
        addFeature(content, "▣   Game Lab", "Explore creative games", () -> openWebsite(HOME));
        addFeature(content, "⌘   Tech Garage", "Explore technology projects", () -> openWebsite(HOME));
        addFeature(content, "₹   Money Builder", "Explore money-learning resources", () -> openWebsite(HOME));
        addFeature(content, "✎   Study Hub", "Explore study resources", () -> openWebsite(HOME));

        TextView note = text("Some feature cards currently open the website homepage. Their individual pages can be connected when their exact URLs are confirmed.",
                12, Color.rgb(157, 174, 193), false);
        LinearLayout.LayoutParams noteLp = new LinearLayout.LayoutParams(-1, -2);
        noteLp.topMargin = dp(14);
        content.addView(note, noteLp);

        LinearLayout bottom = new LinearLayout(this);
        bottom.setGravity(Gravity.CENTER);
        bottom.setPadding(dp(8), dp(10), dp(8), dp(10));
        bottom.setBackgroundColor(Color.rgb(16, 29, 46));
        TextView footer = text("HOME       WEBSITE       ABOUT JOBS", 12, Color.WHITE, true);
        footer.setGravity(Gravity.CENTER);
        bottom.addView(footer, new LinearLayout.LayoutParams(-1, dp(48)));
        footer.setOnClickListener(v -> openWebsite(HOME));
        root.addView(bottom, new FrameLayout.LayoutParams(-1, dp(58), Gravity.BOTTOM));

        // Keep the scroll content clear of the bottom navigation.
        scroll.setPadding(0, 0, 0, dp(62));
        setContentView(root);
    }

    private void addFeature(LinearLayout parent, String name, String subtitle, Runnable action) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(16), dp(13), dp(16), dp(13));
        card.setBackground(rounded(panel, 17));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.topMargin = dp(10);
        parent.addView(card, lp);
        card.addView(text(name, 17, Color.WHITE, true));
        TextView sub = text(subtitle, 13, Color.rgb(177, 194, 211), false);
        LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(-1, -2);
        slp.topMargin = dp(4);
        card.addView(sub, slp);
        card.setOnClickListener(v -> action.run());
    }

    private void openWebsite(String url) {
        showingWeb = true;
        root = new FrameLayout(this);
        root.setBackgroundColor(bg);
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setBackgroundColor(bg);
        Button back = actionButton("←  App home", () -> showDashboard());
        container.addView(back, new LinearLayout.LayoutParams(-1, dp(52)));

        webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setMediaPlaybackRequiresUserGesture(true);
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                String host = uri.getHost();
                if (host != null && host.equals("srisutharsan-tech.github.io")) return false;
                try { startActivity(new Intent(Intent.ACTION_VIEW, uri)); }
                catch (Exception e) { Toast.makeText(MainActivity.this, "Unable to open link", Toast.LENGTH_SHORT).show(); }
                return true;
            }
        });
        container.addView(webView, new LinearLayout.LayoutParams(-1, 0, 1));
        root.addView(container);
        setContentView(root);
        webView.loadUrl(url);
    }

    private int dp(int value) {
        return (int)(value * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override public void onBackPressed() {
        if (showingWeb && webView != null && webView.canGoBack()) webView.goBack();
        else if (showingWeb) showDashboard();
        else super.onBackPressed();
    }

    @Override protected void onDestroy() {
        if (webView != null) {
            webView.stopLoading();
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }
}
