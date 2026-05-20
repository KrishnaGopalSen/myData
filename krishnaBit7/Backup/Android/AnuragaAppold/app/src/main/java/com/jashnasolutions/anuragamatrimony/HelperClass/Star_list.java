package com.jashnasolutions.anuragamatrimony.HelperClass;

public class Star_list {
    public String name;
    public boolean checked;

    public Star_list(String name, boolean checked) {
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