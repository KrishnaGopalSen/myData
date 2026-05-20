package com.jashnasolutions.anuragamatrimony.HelperClass;

import ir.mirrajabi.searchdialog.core.Searchable;

public class SampleModel implements Searchable {
    private String mTitle;
    private String num;

    public SampleModel(String title) {
        mTitle = title;
        num = num;
    }

    @Override
    public String getTitle() {
        return mTitle;
    }

    public SampleModel setTitle(String title) {
        mTitle = title;
        return this;
    }
}
