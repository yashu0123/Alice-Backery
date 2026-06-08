package com.project.AliceAndBackery.impl;

import com.project.AliceAndBackery.Frosting;
import org.springframework.stereotype.Component;

@Component
public class FrostingImpl implements Frosting {

        @Override
        public void getFrostingType(){
            System.out.println("Frosting Type : Straberry Flavour");
    }
}
