/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DataStruct;

/**
 *
 * @author audia
 */
public class Node {
    int value;
    Node parent;
    Node leftRoot;
    Node rightRoot;
    
    public Node() {
        this.value = 0;
        this.parent= null;
        this.rightRoot = null;
        this.leftRoot = null;
    }
    public void addValue(int newValue){
        int val = this.value;
        if(val==0){
            this.value = newValue;
        }
        else if(val != 0){
            if(val < newValue){
                if(this.rightRoot == null){
                    this.rightRoot = new Node();
                    this.rightRoot.parent=this;
                }
                this.rightRoot.addValue(newValue);
            }
            else{
                if(this.leftRoot == null){
                    this.leftRoot = new Node();
                    this.leftRoot.parent = this;
                }
                this.leftRoot.addValue(newValue);
            }
                
        }
    }
    public boolean containsValue(int value) {
    if (this.value == value) {
        return true;
    } else if (value > this.value) {
        if (this.rightRoot != null) {
            return this.rightRoot.containsValue(value);
        }
    } else {
        if (this.leftRoot != null) {
            return this.leftRoot.containsValue(value);
        }
    }
    return false;
}
    public void removeValue(int value2){
        if(this.value == value2){
            
        }
    }
    public Node findMinimValueNode(){
        if(this.leftRoot==null)
            return this;
        else
            return this.leftRoot.findMinimValueNode();
            
    }
    public Node findMaximumValueNode(){
        if(this.rightRoot==null)
            return this;
        else
            return this.rightRoot.findMaximumValueNode();
    }

    @Override
    public String toString() {
        String result = " ";
        result += this.value + " ";
        
        if (this.leftRoot != null) {
            result += this.leftRoot.toString();
        }
        
        if (this.rightRoot != null) {
            result += this.rightRoot.toString();
        }
        return result;
       
    }
    
 
   
}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    



















































































































































































































































































































































































//
//    public void removeValue(int targetValue) {
//        if (this.value == targetValue) {
//            if (this.leftChild != null) {
//                Node maxLeftChild = this.leftChild.findMaxValueNode();
//                this.value = maxLeftChild.value;
//                maxLeftChild.removeValue(maxLeftChild.value);
//            } else if (this.rightChild != null) {
//                Node minRightChild = this.rightChild.findMinValueNode();
//                this.value = minRightChild.value;
//                minRightChild.removeValue(minRightChild.value);
//            } else {
//                if (this.parent != null) {
//                    if (this.parent.leftChild == this) {
//                        this.parent.leftChild = null;
//                    } else if (this.parent.rightChild == this) {
//                        this.parent.rightChild = null;
//                    }
//                    this.parent = null;
//                }
//            }
//        } else if (targetValue > this.value && this.rightChild != null) {
//            this.rightChild.removeValue(targetValue);
//        } else if (targetValue <= this.value && this.leftChild != null) {
//            this.leftChild.removeValue(targetValue);
//        }
//    }
//

//
//    private Node findMinValueNode() {
//        Node current = this;
//        while (current.leftChild != null) {
//            current = current.leftChild;
//        }
//        return current;
//    }
//
//    private Node findMaxValueNode() {
//        Node current = this;
//        while (current.rightChild != null) {
//            current = current.rightChild;
//        }
//        return current;
//    }
//Метод removeValue в классе Node предназначен для удаления узла с заданным значением из бинарного дерева.
//Вот, что происходит в этом методе:
//
//1. Сначала метод проверяет, равно ли значение текущего узла целевому значению.
//Если это так, то выполняется следующая проверка:
//
//2. Если у текущего узла есть левый потомок, то находится узел с максимальным значением
//в левом поддереве и его значение заменяет значение текущего узла.
//Затем метод рекурсивно вызывается для удаления узла с максимальным значением из левого поддерева.
//
//3. Если у текущего узла есть правый потомок, то находится узел с минимальным
//значением в правом поддереве и его значение заменяет значение текущего узла.
//Затем метод рекурсивно вызывается для удаления узла с минимальным значением из правого поддерева.
//
//4. Если у текущего узла нет потомков, то проверяется, есть ли у него родитель.
//Если есть, то обновляется ссылка родителя на текущий узел (т.е. ссылка на текущий узел заменяется на null).
//Затем ссылка родителя текущего узла также обновляется на null.
//
//5. Если значение целевого узла больше значения текущего узла и у текущего узла есть правый потомок,
//то метод рекурсивно вызывается для удаления целевого узла из правого потомка.
//
//6. Если значение целевого узла меньше или равно значению текущего узла и у текущего узла
//есть левый потомок, то метод рекурсивно вызывается для удаления целевого узла из левого потомка.
//
//В результате выполнения метода removeValue, узел с заданным значением будет
//удален из бинарного дерева, при условии, что он существует в дереве.

   


   


