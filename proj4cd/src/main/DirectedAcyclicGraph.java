package main;

import java.util.ArrayList;
import java.util.HashSet;

public class DirectedAcyclicGraph<T> {
    HashSet<Node> vertices;

    private class Node {
        T value;
        ArrayList<Node> children;

        public Node(T value) {
            this.value = value;
            this.children = new ArrayList<Node>();
        }

        public Node(T value, ArrayList<Node> children) {
            this.value = value;
            this.children = children;
        }

        public void addChildren(Node c) {
            this.children.add(c);
        }

        public ArrayList<Node> getNeighbors() {
            return this.children;
        }

        public T val() {
            return this.value;
        }
    }

    public DirectedAcyclicGraph() {
        vertices = new HashSet<Node>();
    }

    public void addVertex(T value) {
        if (value == null || getVertex(value) != null) {
            return;
        }
        Node newNode = new Node(value);
        vertices.add(newNode);
    }

    public void addDir(T parent, T child) {
        if (parent == null || child == null) {
            return;
        }
        if (getVertex(parent) == null) {
            addVertex(parent);
        }
        if (getVertex(child) == null) {
            addVertex(child);
        }
        Node parentNode = getVertex(parent);
        Node childNode = getVertex(child);
        parentNode.addChildren(childNode);
    }

    public ArrayList<T> getChildren(T value) {
        Node cur = getVertex(value);
        ArrayList<T> ret = new ArrayList<>();
        if (cur == null) {
            return ret;
        }
        for (Node n : getVertices(cur)) {
            ret.add(n.val());
        }
        return ret;
    }

    /* we might not want to implement it. */
    public void removeVertex(T value) {
        if (getVertex(value) == null) {
            return;
        }
    }

    private Node getVertex(T value) {
        for (Node node : vertices) {
            if (node.value.equals(value)) {
                return node;
            }
        }
        return null;
    }

    private ArrayList<Node> getVertices(Node n) {
        ArrayList<Node> ret = new ArrayList<>();
        ret.add(n);
        for (Node node : n.getNeighbors()) {
            ret.addAll(getVertices(node));
        }
        return ret;
    }

}
