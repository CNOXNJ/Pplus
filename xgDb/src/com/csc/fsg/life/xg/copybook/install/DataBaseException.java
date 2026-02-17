package com.csc.fsg.life.xg.copybook.install;

public class DataBaseException
    extends Exception
{
    private static final long serialVersionUID = 4764004729286049129L;

    /**
     * Creates new DataBaseException without detail message.
     */
    public DataBaseException() {
    }

    /**
     * Constructs an DataBaseException with the specified detail message.
     *
     * @param message - (String) the exception detail message.
     */
    public DataBaseException(String message) {
        super(message);
    }
}
