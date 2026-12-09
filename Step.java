import java.util.*;

public class Step {
    String direction; 
    int num; 
    String label; 

    public Step(String operation)
    {
        this.direction = operation;
    }

    //instruction with numbers attached 
    public Step(String operation, int num)
    {
        direction = operation; 
        this.num = num; 
    }

    //instruction with letters attached
    public Step(String operation, String label)
    {
        this.direction = operation; 
        this.label = label;
    }

    public String toString() {
        if (label != null)
            return direction + " " + label;
        if (direction.equals("PUSH") || direction.equals("JUMP") || direction.equals("JUMP_IF_TRUE"))
            return direction + " " + num;
        return direction;
    }
}
