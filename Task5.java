// Complete the subtractSummation method
//ASSIGNMENT TASK MUST SUBMIT
public class Task5 {

    //===================================TASK#5===================================
    // This method takes only 1 parameter which is root of the given tree
    // This method returns an Integer
    // At times you may need to typeCast root.elem to Integer
    // You can use extra helper private static methods with extra extra params as per need

    private static Integer sumSubtree(BTNode node){
        if (node == null ) {
            return 0;
        }
        return (Integer)node.elem + sumSubtree(node.left) + sumSubtree(node.right);
    }

    public static Integer subtractSummation( BTNode root ){

        return sumSubtree(root.left) - sumSubtree(root.right);
    }
    //============================================================================

}
