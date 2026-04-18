package org.example.assignment9.Factories;

import org.example.assignment9.*;

public class CasualFactory implements GarmentFactory {
    public Top createTop() { return new CasualTop(); }
    public Pants createPants() { return new CasualPants(); }
    public Shoes createShoes() { return new CasualShoes(); }
}
