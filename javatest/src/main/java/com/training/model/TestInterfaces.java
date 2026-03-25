package com.training.model;

import java.util.ArrayList;

public class TestInterfaces {
    public static void main(String[] args) {
        ArrayList<Detailable> detailableArrayList = new ArrayList<>();
        detailableArrayList.add(new CheckingAccount(416, "Jimmy"));

        detailableArrayList.add(new HomeInsurance());


    }
}
