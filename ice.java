import java.util.LinkedList;
import java.util.Queue;

class ice{
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data= data;
            this.left= null;
            this.right= null;
        }
    }
    static class BinaryTree{
        static int idx=-1;
        public static Node builderTre(int[] node){
            idx++;
            if(node[idx]== -1){
                return null;
            }
            Node newNode= new Node(node[idx]);

            newNode.left= builderTre(node);
            newNode.right= builderTre(node);

            return newNode;
        }
    }
    public static void Preorder(Node root){
        if(root== null) return;
        System.out.print(root.data +" ");
        Preorder(root.left);
        Preorder(root.right);
    }

    public static void LeveOFtree(Node root){
        int count=0;
        if(root==null)return;
        Queue<Node> q= new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()){
            Node currNode=q.remove();
            if(currNode==null){
                System.out.println();
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }else {
                System.out.print(currNode.data+" ");
                count++;
                if(currNode.left!=null){
                    q.add(currNode.left);
                }if(currNode.right!=null){
                    q.add(currNode.right);
                }
            }
        }
        System.out.println("total number of node : "+ count);
    }

    public static int Printsum(Node root){
        if(root== null) return 0;
        int leftNode= Printsum(root.left);
        int rightNode= Printsum(root.right);
        return leftNode+rightNode+root.data;
    } public static int height( Node root){
        if(root==null)return 0;
        int heightleft= height(root.left);
        int heightright= height(root.right);
        int Max_height= Math.max(heightleft, heightright) +1;
        return Max_height;
    }
        //
    public static void main(String[] args){
        int[] node= {8,6,4,3,-1,-1,5,-1,-1,7,-1,-1,11,-1,12,10,-1,-1,-1};
        BinaryTree Tree= new BinaryTree();
        Node root= Tree.builderTre(node);
        //Preorder(root);
        LeveOFtree(root);
        System.out.println("Sum of Node : "+ Printsum(root));
        System.out.println("height of Node : "+ height(root));
    }
}