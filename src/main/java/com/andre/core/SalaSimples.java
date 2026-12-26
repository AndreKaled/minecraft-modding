package com.andre.core;

public record SalaSimples(int width, int height, int depth) {
    public boolean parede(int x, int y, int z){
        return x == 0 || x == width -1
                || y == 0 || y == height -1
                || z == 0 || z == depth -1;
    }
}
