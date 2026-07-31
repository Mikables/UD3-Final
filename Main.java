/********************************************
*	AUTHORS:	<your name>
* COLLABORATORS: <name of peer, tutor, instructor>
*	LAST MODIFIED:	<date of last change>
********************************************/

/********************************************
*	<TITLE OF PROGRAM>
*********************************************
*	PROGRAM DESCRIPTION:
*	<1-2 sentences describing overall program>
*********************************************
*	ALGORITHM:
*	<Pseudocode here>
*********************************************
*	STATIC METHODS:
* <UML style list of static methods>
*********************************************
*	ALL IMPORTED PACKAGES NEEDED AND PURPOSE:
 *	Not used for UD1
*	<ex: Scanner= used for console input>
*********************************************/

// <IMPORTS GO HERE - Not used for UD1>

public class Main 
{

  /***** CONSTANT SECTION *****/

  public static void main(String[] args)
  {
    Country germany = new Country("Germany", 256000, 84000000, 16.6, 28.0, 4800000);

    Country canada = new Country("Canada", 520000, 41400000, 10.6, 28.0, 1482400);

    Country japan = new Country("Japan", 211846, 122400000, 15.4, 30.0, 2500000);


    System.out.println(germany.getName());
    System.out.println(germany.calculateUnemploymentRate());

    System.out.println(canada.getName());
    System.out.println(canada.calculateUnemploymentRate());

    System.out.println(japan.getName());
    System.out.println(japan.calculateUnemploymentRate());

    
  }
  /***** STATIC METHODS *****/
}
