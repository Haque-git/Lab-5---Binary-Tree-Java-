// Complete the levelSum method
//ASSIGNMENT TASK MUST SUBMIT
public class Task6 {

    //===================================TASK#6===================================
    // This method takes only 1 parameter which is root of the given tree
    // This method returns an Integer
    // At times you may need to typeCast root.elem to Integer
    // You can use extra helper private static methods with extra extra params as per need

    private static Integer levelSum(BTNode node, int level, boolean isOddLevel) {
        if (node == null) {
            return 0;
        }
        

        boolean isCurrentLevelOdd = (level % 2 != 0);
        int currentNodeValue = (isOddLevel == isCurrentLevelOdd) ? (Integer) node.elem : 0;
    
        return currentNodeValue 
                + levelSum(node.left, level + 1, isOddLevel) 
                + levelSum(node.right, level + 1, isOddLevel);
    }

    public static Integer levelSum( BTNode root ){

        return levelSum(root, 0, true) - levelSum(root, 0, false);
    }
    //============================================================================

}
