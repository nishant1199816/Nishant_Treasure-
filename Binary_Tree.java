
import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;
import java.util.LinkedList;
import java.util.Queue;

class Binary_Tree{
    static class Node{
        int data ;
        Node left;
        Node right;
        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree{
        static int idx= -1;
        public static Node buildTree(int[] nodes){
            idx++;
            if(nodes[idx]==-1){
                return null;
            }
            Node newNode= new Node(nodes[idx]);
            newNode.left= buildTree(nodes);
            newNode.right= buildTree(nodes);
            return newNode;
        }
    }
    // ------------->print preorder tree<----------
    public static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    // ------------>print Inorder<----------
    public static void inorder(Node root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }

    //----------->print postorder<-----------
    public static void postorder(Node root){
        if(root==null){
            return;
        }
        postorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);

    }

// --------->print level of tree <-----------
    public static void levelorder(Node root){
        if(root == null) return ;

        Queue<Node> q= new LinkedList<>();
        q.add(root);
        q.add(null);
         int count=0;
        while(!q.isEmpty()){
            Node currNode= q.remove();
            if(currNode==null){
                System.out.println();
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }else{

                System.out.print(currNode.data+" ");
                count++;// increase count for each valid node
                if(currNode.left!=null){
                    q.add(currNode.left);
                }if(currNode.right!=null){
                    q.add(currNode.right);
                }
            }
        }
        System.out.println("total number of node :" + count);

    }
//------------>Print the sum of tree<----------
    public static int  printSum(Node root){
        if(root==null)return 0 ;
        int leftNode= printSum(root.left);
        int rightNode= printSum(root.right);

        return leftNode+ rightNode+root.data;

    }
 //------------->height of a tree <----------
   public static int height(Node root){
        if(root==null)return 0;
        int heightleft= height(root.left);
        int heightright= height(root.right);
        int Max_height= Math.max(heightleft, heightright) +1;
        return Max_height;
   }

//--------->Diameter of tree<---------
public static int Diameter(Node root){
        if(root== null)return 0;
        int dia1= Diameter(root.left);
        int dia2 = Diameter(root.right);
        int dia3= height(root.left)+ height(root.right)+1;

        return Math.max( dia3, Math.max(dia1, dia2));
}
    public static void main(String[] args){
        int[] nodes= {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree= new BinaryTree();
        Node root= tree.buildTree(nodes);
       // preorder(root);
        // inorder(root);
        //postorder(root);
        levelorder(root);
        System.out.println("Sum of Node : "+printSum(root));
        System.out.println("height of tree : "+height(root));
        System.out.println("Diameter of tree : "+ Diameter(root));
    }
}

// checking substring is part of another tree (return true or false )

/*class Solution {

    public boolean isIdentical(TreeNode root, TreeNode subRoot){
        if(root == null && subRoot == null){
            return true;
        }
        if(root == null || subRoot == null){
            return false;
        }
        if(root.val != subRoot.val){
            return false;
        }

        return isIdentical(root.left, subRoot.left) && isIdentical(root.right, subRoot.right);
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot){
        if(subRoot == null) return true;
        if(root == null) return false;

        if(isIdentical(root, subRoot)){
            return true;
        }

        return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }
}*/




