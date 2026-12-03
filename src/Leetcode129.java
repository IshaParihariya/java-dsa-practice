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
class Solution 
{

    int sum=0;

    public int sumNumbers(TreeNode root) 
    {
        //pre order as we need t get all left ones and then get to right ones
        //from the root
        //so its PREORDER 
        //root -> L -> R

        /*
        INORDER : L -> root -> R
        POSTORDER : L -> R -> root
        */

        preOrder(root,0); 

        return sum;

    }

    public void preOrder(TreeNode root,int currNumber)
    {

        if(root==null)
        {
            return;
        }

        currNumber=currNumber*10+root.val; //495

        
        if(root.left==null && root.right==null)
        {
            //a leaf node last one has no children
            
            sum=sum+currNumber;
            return;
        }

        //left side
        preOrder(root.left,currNumber);

        //right side
        preOrder(root.right,currNumber);//491
    }
}
public class Leetcode129 {
    
}
