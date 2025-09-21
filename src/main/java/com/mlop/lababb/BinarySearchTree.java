package com.mlop.lababb;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class BinarySearchTree<T extends Comparable<T>> {

    private Node<T> root;

    // Inserción
    public void insert(T key) {
        Objects.requireNonNull(key, "key no puede ser null");
        root = insertRec(root, key);
    }

    private Node<T> insertRec(Node<T> node, T key) {
        if (node == null) return new Node<>(key);
        int cmp = key.compareTo(node.key);
        if (cmp < 0) node.left = insertRec(node.left, key);
        else if (cmp > 0) node.right = insertRec(node.right, key);
        return node; // duplicados: no hace nada
    }

    // Borrado
    public void delete(T key) {
        Objects.requireNonNull(key, "key no puede ser null");
        root = deleteRec(root, key);
    }

    private Node<T> deleteRec(Node<T> node, T key) {
        if (node == null) return null;
        int cmp = key.compareTo(node.key);
        if (cmp < 0) node.left = deleteRec(node.left, key);
        else if (cmp > 0) node.right = deleteRec(node.right, key);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            Node<T> min = min(node.right);
            node.key = min.key;
            node.right = deleteRec(node.right, min.key);
        }
        return node;
    }

    private Node<T> min(Node<T> node) {
        while (node.left != null) node = node.left;
        return node;
    }

    // Recorridos
    public List<T> preorder() {
        List<T> out = new ArrayList<>();
        preorderRec(root, out);
        return out;
    }

    private void preorderRec(Node<T> n, List<T> out) {
        if (n == null) return;
        out.add(n.key);
        preorderRec(n.left, out);
        preorderRec(n.right, out);
    }

    public List<T> inorder() {
        List<T> out = new ArrayList<>();
        inorderRec(root, out);
        return out;
    }

    private void inorderRec(Node<T> n, List<T> out) {
        if (n == null) return;
        inorderRec(n.left, out);
        out.add(n.key);
        inorderRec(n.right, out);
    }

    public List<T> postorder() {
        List<T> out = new ArrayList<>();
        postorderRec(root, out);
        return out;
    }

    private void postorderRec(Node<T> n, List<T> out) {
        if (n == null) return;
        postorderRec(n.left, out);
        postorderRec(n.right, out);
        out.add(n.key);
    }

    // Impresión de elementos (inorden)
    public void printInOrder() {
        System.out.println(inorder());
    }

    // Helpers
    public boolean contains(T key) {
        return containsRec(root, key);
    }

    private boolean containsRec(Node<T> node, T key) {
        if (node == null) return false;
        int cmp = key.compareTo(node.key);
        if (cmp == 0) return true;
        if (cmp < 0) return containsRec(node.left, key);
        return containsRec(node.right, key);
    }

    public boolean isEmpty() {
        return root == null;
    }
}
