package com.tima.messenger;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private final int blue=Color.rgb(35,119,230), pale=Color.rgb(238,246,255);
    private LinearLayout root, messages;
    private GradientDrawable bg(int c,int r){GradientDrawable d=new GradientDrawable();d.setColor(c);d.setCornerRadius(r);return d;}
    private TextView txt(String s,int z,int c,boolean b){TextView t=new TextView(this);t.setText(s);t.setTextSize(z);t.setTextColor(c);if(b)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return t;}
    private LinearLayout col(){LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setBackgroundColor(Color.WHITE);return l;}
    @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(Color.WHITE);getWindow().setNavigationBarColor(Color.WHITE);getWindow().getDecorView().setSystemUiVisibility(0x00002000|0x00000010);showChats();}
    private void base(String title,String sub){
        root=col();LinearLayout h=new LinearLayout(this);h.setGravity(Gravity.CENTER_VERTICAL);h.setPadding(20,18,20,18);
        h.addView(txt("★",30,blue,true));LinearLayout n=col();n.setPadding(12,0,0,0);n.addView(txt(title,23,Color.rgb(25,50,85),true));n.addView(txt(sub,12,Color.GRAY,false));h.addView(n,new LinearLayout.LayoutParams(0,-2,1));root.addView(h);
        View line=new View(this);line.setBackgroundColor(0xFFEAF0F7);root.addView(line,new LinearLayout.LayoutParams(-1,1));setContentView(root);
    }
    private void showChats(){
        base("TIMA","پیام‌رسان تو ★");TextView hd=txt("گفت‌وگوها",19,Color.BLACK,true);hd.setPadding(20,20,20,12);root.addView(hd);
        addChat("آرمان","سلام! به تیما خوش اومدی ⭐","۱۰:۴۲","آ");
        addChat("گروه دوستان","مریم: چه خبر؟","دیروز","گ");
        addChat("پشتیبانی تیما","به‌زودی در دسترس","یکشنبه","ت");
        TextView note=txt("نسخه آزمایشی تیما • پیام‌ها فعلاً روی همین دستگاه هستند",11,Color.GRAY,false);note.setGravity(Gravity.CENTER);note.setPadding(12,24,12,12);root.addView(note);
    }
    private void addChat(String name,String preview,String time,String initial){
        LinearLayout row=new LinearLayout(this);row.setGravity(Gravity.CENTER_VERTICAL);row.setPadding(18,13,18,13);
        TextView av=txt(initial,19,blue,true);av.setGravity(Gravity.CENTER);av.setBackground(bg(pale,100));row.addView(av,new LinearLayout.LayoutParams(52,52));
        LinearLayout info=col();info.setPadding(13,0,0,0);info.addView(txt(name,16,Color.BLACK,true));info.addView(txt(preview,13,Color.DKGRAY,false));row.addView(info,new LinearLayout.LayoutParams(0,-2,1));row.addView(txt(time,11,Color.GRAY,false));
        row.setOnClickListener(v->showChat(name));root.addView(row);View line=new View(this);line.setBackgroundColor(0xFFF0F3F7);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,1);lp.setMargins(82,0,16,0);root.addView(line,lp);
    }
    private void showChat(String name){
        base(name,"گفت‌وگوی آزمایشی");TextView back=txt("‹  بازگشت به گفتگوها",14,blue,true);back.setPadding(18,12,18,12);back.setOnClickListener(v->showChats());root.addView(back);
        ScrollView scroll=new ScrollView(this);messages=col();messages.setPadding(14,14,14,14);
        TextView hello=txt("سلام! به پیام‌رسان تیما خوش اومدی ⭐",15,Color.DKGRAY,false);hello.setPadding(14,12,14,12);hello.setBackground(bg(pale,22));messages.addView(hello);scroll.addView(messages);root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout composer=new LinearLayout(this);composer.setPadding(10,10,10,10);composer.setGravity(Gravity.CENTER_VERTICAL);
        EditText input=new EditText(this);input.setSingleLine(true);input.setHint("پیامت رو بنویس...");input.setTextSize(14);input.setBackground(bg(pale,28));input.setPadding(16,8,16,8);composer.addView(input,new LinearLayout.LayoutParams(0,48,1));
        Button send=new Button(this);send.setText("ارسال");send.setTextColor(Color.WHITE);send.setBackground(bg(blue,28));LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-2,48);bp.setMargins(8,0,0,0);composer.addView(send,bp);
        send.setOnClickListener(v->{String value=input.getText().toString().trim();if(!value.isEmpty()){TextView bubble=txt(value,15,Color.WHITE,false);bubble.setPadding(14,11,14,11);bubble.setBackground(bg(blue,22));LinearLayout wrap=new LinearLayout(this);wrap.setGravity(Gravity.RIGHT);LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,8,0,8);wrap.addView(bubble);messages.addView(wrap,p);input.setText("");scroll.post(()->scroll.fullScroll(View.FOCUS_DOWN));}});
        root.addView(composer);
    }
}
