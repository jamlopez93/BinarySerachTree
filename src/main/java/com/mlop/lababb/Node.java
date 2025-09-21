package com.mlop.lababb;

final class Node<T extends Comparable<T>> {
    T key;
    Node<T> left, right;

    Node(T key) {
        this.key = key;
    }
}
