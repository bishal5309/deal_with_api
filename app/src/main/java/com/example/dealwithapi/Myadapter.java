package com.example.dealwithapi;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class Myadapter extends BaseAdapter {

    public Context context;
    public ArrayList<info> infos;
    public Myadapter(Context context ,  ArrayList<info> infos){
        this.context = context;
        this.infos = infos;
    }
    @Override
    public int getCount() {
        return infos.size();
    }

    @Override
    public Object getItem(int i) {
        return infos.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {

        view = LayoutInflater.from(context).inflate(R.layout.adapter,viewGroup,false);

        TextView name , email , phone;
        name = view.findViewById(R.id.name);
        email = view.findViewById(R.id.email);
        phone = view.findViewById(R.id.phone);

        info info = infos.get(i);

        name.setText(info.name);
        email.setText(info.email);
        phone.setText(info.phone);


        return view;
    }
}
