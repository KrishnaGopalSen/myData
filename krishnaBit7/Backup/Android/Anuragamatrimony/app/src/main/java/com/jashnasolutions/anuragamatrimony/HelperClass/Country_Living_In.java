package com.jashnasolutions.anuragamatrimony.HelperClass;

public class Country_Living_In {
    public String name;
    public boolean checked;

    public Country_Living_In(String name, boolean checked) {
        this.name = name;
        this.checked = checked;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setChecked(boolean checked) {
        this.checked = checked;
    }

    public boolean isChecked() {
        return checked;
    }
}