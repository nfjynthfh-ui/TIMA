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
    private final int bg=Color.rgb(17,18,24), panel=Color.rgb(29,30,39), muted=Color.rgb(145,148,160);
    private final int blue=Color.rgb(92,126,246), purple=Color.rgb(135,91,210), white=Color.WHITE;
    private LinearLayout root, messageList;
    private ScrollView messageScroll;

    private GradientDrawable shape(int color,int radius){
        GradientDrawable d=new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d;
    }
    private TextView text(String value,int size,int color,boolean bold){
        TextView t=new TextView(this); t.setText(value); t.setTextSize(size); t.setTextColor(color);
        if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD); return t;
    }
    private LinearLayout column(){ LinearLayout l=new LinearLayout(this); l.setOrientation(1); return l; }
    private void setupWindow(){
        getWindow().setStatusBarColor(panel); getWindow().setNavigationBarColor(Color.BLACK);
        getWindow().getDecorView().setSystemUiVisibility(0);
    }
    @Override public void onCreate(Bundle state){ super.onCreate(state); setupWindow(); showChats(); }

    private void setRoot(){
        root=column(); root.setBackgroundColor(bg); setContentView(root);
    }
    private TextView circle(String label,int color,int diameter){
        TextView a=text(label,19,white,true); a.setGravity(Gravity.CENTER); a.setBackground(shape(color,diameter)); return a;
    }
    private void showChats(){
        setRoot();
        LinearLayout top=new LinearLayout(this); top.setGravity(Gravity.CENTER_VERTICAL); top.setPadding(18,18,18,16); top.setBackgroundColor(panel);
        TextView settings=text("⚙",25,white,false); top.addView(settings,new LinearLayout.LayoutParams(42,48));
        TextView title=text("تیما",27,white,true); title.setGravity(Gravity.CENTER); top.addView(title,new LinearLayout.LayoutParams(0,48,1));
        TextView search=text("⌕",32,white,false); search.setGravity(Gravity.CENTER); top.addView(search,new LinearLayout.LayoutParams(42,48));
        root.addView(top);

        LinearLayout list=column(); list.setBackgroundColor(bg);
        addChat(list,"گپ کالاف","HOSSEIN: سلام، خوبی؟","۲۱:۴۸","ک",0xFF1768B7,"124");
        addChat(list,"دوستان تیما","علی: کی آنلاین میای؟","۲۱:۳۹","د",0xFF168C83,"8");
        addChat(list,"آرش","آخرین پیام: باشه داداش","۲۱:۲۱","آ",0xFF414B62,"2");
        addChat(list,"گروه ماینکرافت","محمد: سرور آماده‌ست؟","۲۰:۵۴","م",0xFF7651A8,"");
        addChat(list,"پشتیبانی تیما","به تیما خوش اومدی ⭐","دیروز","T",blue,"");
        ScrollView scroll=new ScrollView(this); scroll.addView(list); root.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
        bottomBar();
    }
    private void addChat(LinearLayout list,String name,String preview,String time,String initial,int color,String unread){
        LinearLayout row=new LinearLayout(this); row.setGravity(Gravity.CENTER_VERTICAL); row.setPadding(18,13,18,13);
        TextView avatar=circle(initial,color,100); row.addView(avatar,new LinearLayout.LayoutParams(58,58));
        LinearLayout info=column(); info.setPadding(14,0,0,0);
        info.addView(text(name,17,white,true));
        TextView p=text(preview,14,0xFFAAAAB3,false); p.setMaxLines(1); p.setEllipsize(android.text.TextUtils.TruncateAt.END);
        info.addView(p); row.addView(info,new LinearLayout.LayoutParams(0,-2,1));
        LinearLayout right=column(); right.setGravity(Gravity.CENTER);
        right.addView(text(time,12,muted,false));
        if(!unread.isEmpty()){
            TextView badge=text(unread,12,white,true); badge.setGravity(Gravity.CENTER); badge.setBackground(shape(blue,50));
            LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(42,27); bp.topMargin=7; right.addView(badge,bp);
        }
        row.addView(right); row.setOnClickListener(v->showChat(name,initial,color));
        list.addView(row); View line=new View(this); line.setBackgroundColor(0xFF292A33);
        LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,1); lp.setMargins(90,0,16,0); list.addView(line,lp);
    }
    private void bottomBar(){
        LinearLayout bar=new LinearLayout(this); bar.setBackgroundColor(Color.rgb(13,14,19)); bar.setPadding(8,9,8,8);
        String[] labels={"ویدئو","کاوش","مخاطبین","گفتگوها","پروفایل"};
        String[] icons={"▣","▦","◎","✉","⌂"};
        for(int i=0;i<labels.length;i++){
            final int index=i; LinearLayout item=column(); item.setGravity(Gravity.CENTER);
            int c=i==3?blue:muted;
            item.addView(text(icons[i],24,c,true));
            item.addView(text(labels[i],11,c,i==3));
            item.setOnClickListener(v->{ if(index!=3) Toast.makeText(this,"این بخش در نسخه‌های بعدی تیما اضافه می‌شود",Toast.LENGTH_SHORT).show();});
            bar.addView(item,new LinearLayout.LayoutParams(0,58,1));
        }
        root.addView(bar);
    }
    private void showChat(String name,String initial,int avatarColor){
        setRoot();
        LinearLayout header=new LinearLayout(this); header.setGravity(Gravity.CENTER_VERTICAL); header.setPadding(12,12,12,12); header.setBackgroundColor(panel);
        TextView back=text("‹",36,white,false); back.setGravity(Gravity.CENTER); back.setOnClickListener(v->showChats());
        header.addView(back,new LinearLayout.LayoutParams(38,54));
        TextView av=circle(initial,avatarColor,100); LinearLayout.LayoutParams ap=new LinearLayout.LayoutParams(48,48); ap.setMargins(6,0,10,0); header.addView(av,ap);
        LinearLayout title=column(); title.addView(text(name,18,white,true)); title.addView(text("آخرین بازدید: اخیراً",12,muted,false));
        header.addView(title,new LinearLayout.LayoutParams(0,-2,1));
        TextView call=text("☎",23,white,false); call.setPadding(10,0,10,0); header.addView(call);
        TextView more=text("⋮",25,white,false); header.addView(more);
        root.addView(header);

        messageScroll=new ScrollView(this);
        LinearLayout chatBg=column(); chatBg.setPadding(14,18,14,16);
        chatBg.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xFF101B38,0xFF20243D,0xFF11131D}));
        messageList=column(); messageList.setBackgroundColor(Color.TRANSPARENT);
        addBubble("سلام داداش خوبی؟",false);
        addBubble("سلام! خوش اومدی به تیما ⭐",true);
        addBubble("اینجا می‌تونیم راحت چت کنیم",false);
        chatBg.addView(messageList); messageScroll.addView(chatBg);
        root.addView(messageScroll,new LinearLayout.LayoutParams(-1,0,1));

        LinearLayout composer=new LinearLayout(this); composer.setGravity(Gravity.CENTER_VERTICAL); composer.setPadding(12,10,12,10); composer.setBackgroundColor(panel);
        TextView emoji=text("☺",25,muted,false); composer.addView(emoji,new LinearLayout.LayoutParams(38,48));
        EditText input=new EditText(this); input.setSingleLine(true); input.setTextColor(white); input.setHintTextColor(muted); input.setHint("پیام"); input.setTextSize(16);
        input.setPadding(15,0,15,0); input.setBackground(shape(0xFF383943,40));
        composer.addView(input,new LinearLayout.LayoutParams(0,48,1));
        TextView attach=text("＋",27,muted,false); attach.setPadding(9,0,8,0); composer.addView(attach);
        TextView send=text("➤",24,white,true); send.setGravity(Gravity.CENTER); send.setBackground(shape(blue,100));
        composer.addView(send,new LinearLayout.LayoutParams(48,48));
        send.setOnClickListener(v->{String s=input.getText().toString().trim(); if(!s.isEmpty()){addBubble(s,true);input.setText("");messageScroll.post(()->messageScroll.fullScroll(View.FOCUS_DOWN));}});
        root.addView(composer);
    }
    private void addBubble(String value,boolean mine){
        LinearLayout line=new LinearLayout(this); line.setGravity(mine?Gravity.RIGHT:Gravity.LEFT);
        TextView bubble=text(value,16,white,false); bubble.setPadding(15,11,15,11);
        bubble.setBackground(shape(mine?purple:0xFF292A32,24));
        LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-2,-2); bp.setMargins(0,6,0,6); bubble.setMaxWidth((int)(getResources().getDisplayMetrics().widthPixels*0.78f));
        line.addView(bubble,bp); messageList.addView(line);
    }
}
