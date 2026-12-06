/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {

    static int[] arr = new int[200]; // declear outside because every call new array creat.
     static int i;
    static int[] tree(TreeNode root){
        if(root==null){
            return null;
        }
        if(root.left == null && root.right == null){
            arr[i]=root.val;
            i++;
        }
        tree(root.left);
        tree(root.right);

    return arr;
    }
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
       
        i=0;
        arr = new int[200];

        int[] arr1 = tree(root1);
        int[] r1 = Arrays.copyOf(arr1, i);  // use to remove unused index.
        
        i=0;
        arr = new int[200];

        int[] arr2 = tree(root2);
        int[] r2 = Arrays.copyOf(arr2, i);

   return Arrays.equals(r1, r2);
    }
}
