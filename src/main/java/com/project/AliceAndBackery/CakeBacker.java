package com.project.AliceAndBackery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CakeBacker {

    @Autowired
    Frosting frosting;

    @Autowired
    Syrup syrup;

    public void bakeCake(){
        syrup.getSyrupType();
        frosting.getFrostingType();
    }
}
