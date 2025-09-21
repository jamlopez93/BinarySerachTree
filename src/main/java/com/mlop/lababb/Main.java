package com.mlop.lababb;

public class Main {
    public static void main(String[] args) {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        int[] datos = {50, 30, 70, 20, 40, 60, 80};

        for (int x : datos) bst.insert(x);

        System.out.println("Preorden (lista): " + bst.preorder());
        System.out.println("Inorden  (lista): " + bst.inorder());
        System.out.println("Posorden (lista): " + bst.postorder());

        System.out.print("Impresión (inorden): ");
        bst.printInOrder();

        bst.delete(20); // hoja
        bst.delete(30); // un hijo
        bst.delete(50); // dos hijos

        System.out.println("Inorden tras borrados: " + bst.inorder());
    }
}
