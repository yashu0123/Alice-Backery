package com.project.AliceAndBackery.impl;

import com.project.AliceAndBackery.Syrup;
import org.springframework.stereotype.Component;

@Component
public class SyrupImpl implements Syrup {

    @Override
    public void getSyrupType() {
        System.out.println("Syrup Type : Straberry Flavour");
    }
}
