package finalproject;

/**
 * Small helpers for the text that travels between client and server.
 * The parts of a command are separated by |, so a | inside a title must be
 * written in another way. % is the escape character.
 * @author Alamgir
 */
public class Protocol {

    //every error reply starts with this, so the client can show it in red
    public static final String ERROR = "ERROR: ";

    /**
     * Makes a value safe to put between two | characters
     * @param value title, artist or album
     * @return the value with % and | replaced
     */
    public static String encode(String value)
    {
        if (value == null)
        {
            return "";
        }
        // % first, or the % from %7C would be replaced again
        return value.replace("%", "%25").replace("|", "%7C");
    }

    /**
     * Turns an encoded value back into the real text
     * @param value text from encode
     * @return the original value
     */
    public static String decode(String value)
    {
        // the other way around from encode
        return value.replace("%7C", "|").replace("%25", "%");
    }
}
