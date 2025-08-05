package OOP3;/*
Author: Azarya Silaen
 */

public class DigraphCaptchaMaker {
    //Attribute
    String consonants;
    //Constructor
    public DigraphCaptchaMaker(){
        consonants = "BCDFGHJKLMNPQRSTVWXYZ";
    }
    /**
     * Generates a random integer
     * between 0 to 9 inclusive
     * @return returns a single digit integer
     */
    public int getRandomInteger(){
        /*implementation not shown*/
        return Formula.randomInt(1,10);
    }
    /**
     * Generates a random letter from text
     * @param: text is any text with no space in between
     * @pre-condition: is NOT null
     * @return a single letter from text
     */
    public String getRandomLetter(String text){
        int random = (int)(Math.random()*(text.length()));
        return text.substring(random,random+1);
    }
    /**
     * A common h-Digraph is made by generating a random consonant
     * combined with a letter“h”. A common each h-Digraph can be one of these (Ch, Sh, or Th)
     * The method first generates a common h-Digraph (Ch, Sh, or Th)
     * if a common h-Digraph cannot be made,
     * then a least common h-digraph should be made
     * by randomly choosing between the least common h-Digraphs (Ph or Wh)
     * @return: a common or least common h-Digraph
     */
    public String getHDigraph(){
        String randomLet = getRandomLetter(consonants);
        if (randomLet.equals("c")) {
            return "Ch";
        }
        else if (randomLet.equals("s")) {
            return "Sh";
        }
        else if (randomLet.equals("t")) {
            return "Th";
        }
        else {
            int random = Formula.randomInt(1,2);
            if (random == 1) {
                return "Ph";
            }
            else {
                return "Wh";
            }
        }
    }
        /*to be implemented in part b*/
}
