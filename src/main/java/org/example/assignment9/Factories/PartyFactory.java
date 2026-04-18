package org.example.assignment9.Factories;

import org.example.assignment9.*;

public class PartyFactory implements GarmentFactory {
    public Top createTop() { return new PartyTop(); }
    public Pants createPants() { return new PartyPants(); }
    public Shoes createShoes() { return new PartyShoes(); }
}