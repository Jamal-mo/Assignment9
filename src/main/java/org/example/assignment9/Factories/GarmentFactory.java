package org.example.assignment9.Factories;

import org.example.assignment9.Pants;
import org.example.assignment9.Shoes;
import org.example.assignment9.Top;

public interface GarmentFactory {
    Top createTop();
    Pants createPants();
    Shoes createShoes();
}
