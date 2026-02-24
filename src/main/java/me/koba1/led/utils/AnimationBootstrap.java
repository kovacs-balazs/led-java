package me.koba1.led.utils;

import me.koba1.led.animations.idle.RainbowAnimation;
import me.koba1.led.animations.idle.SolidAnimation;
import me.koba1.led.animations.idle.WaveAnimation;

public class AnimationBootstrap {

    public static void init() {
        try {
            Class.forName(SolidAnimation.class.getName());
            Class.forName(WaveAnimation.class.getName());
            Class.forName(RainbowAnimation.class.getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
