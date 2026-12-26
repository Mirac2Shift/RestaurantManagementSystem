package com.restoran.masa;

public class Table {
    private String id;
    private int gorunenNo;
    private int kapasite;

    public Table(String id, int gorunenNo, int kapasite) {
        this.id = id;
        this.gorunenNo = gorunenNo;
        this.kapasite = kapasite;
    }

    public String getId() {
        return id;
    }

    public int getGorunenNo() {
        return gorunenNo;
    }

    public int getKapasite() {
        return kapasite;
    }
}