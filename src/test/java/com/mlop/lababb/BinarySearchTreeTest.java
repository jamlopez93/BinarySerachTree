package com.mlop.lababb;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class BinarySearchTreeTest {

    @Test
    void insertAndTraversalsWork() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        int[] datos = {5, 3, 7, 2, 4, 6, 8};
        for (int x : datos) bst.insert(x);

        assertEquals(List.of(5,3,2,4,7,6,8), bst.preorder());
        assertEquals(List.of(2,3,4,5,6,7,8), bst.inorder());
        assertEquals(List.of(2,4,3,6,8,7,5), bst.postorder());
    }

    @Test
    void deleteCasesWork() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        int[] datos = {50, 30, 70, 20, 40, 60, 80};
        for (int x : datos) bst.insert(x);

        bst.delete(20); // hoja
        assertFalse(bst.contains(20));
        assertEquals(List.of(30,40,50,60,70,80), bst.inorder());

        bst.delete(30); // un hijo
        assertFalse(bst.contains(30));
        assertEquals(List.of(40,50,60,70,80), bst.inorder());

        bst.delete(70); // dos hijos
        assertFalse(bst.contains(70));
        assertEquals(List.of(40,50,60,80), bst.inorder());
    }

    @Test
    void emptyAndContains() {
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        assertTrue(bst.isEmpty());
        bst.insert(1);
        assertFalse(bst.isEmpty());
        assertTrue(bst.contains(1));
        assertFalse(bst.contains(2));
    }
}
