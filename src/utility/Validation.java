
package utility;


/**
 * Contains reusable validation methods.
 */

public class Validation {



    public static boolean isValidProduct(
            String name,
            double price,
            int quantity){


        if(name == null || name.trim().isEmpty()){

            return false;

        }


        if(price <= 0){

            return false;

        }
        if(quantity < 0){

            return false;

        }
        else{
        return true;
        }

    }
}