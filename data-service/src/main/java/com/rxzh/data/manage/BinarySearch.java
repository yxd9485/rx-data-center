package com.rxzh.data.manage;

import java.util.LinkedList;
import java.util.Queue;

/**
 * description: 描述<br/>
 *
 * @author XiaoDong.Yang
 * @date: 2024/11/29 11:16
 */
public class BinarySearch {

    public static int levelOfBinaryTree(TreeNode root) {
        if (root == null) {
            return 0;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        int level = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (node.left!= null) {
                    queue.add(node.left);
                }
                if (node.right!= null) {
                    queue.add(node.right);
                }
            }
            level++;
        }
        return level;
    }

    public static void main(String[] args) {

    }

   public static class TreeNode {
       int val;
       TreeNode left;
       TreeNode right;

       TreeNode(int val) {
           this.val = val;
           this.left = null;
           this.right = null;
       }
   }



}
