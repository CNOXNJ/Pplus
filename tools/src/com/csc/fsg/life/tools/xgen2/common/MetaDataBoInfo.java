package com.csc.fsg.life.tools.xgen2.common;


public class MetaDataBoInfo
{
    private String name = "";
    private String pkg = "";
    
    public MetaDataBoInfo(String name, String pkg)
    {
       this.name = name;
       this.pkg = pkg;
    }
    
    public String getName()
    {
        return name;
    }
    
    public String getPkg()
    {
        return pkg;
    }

    /* (non-Javadoc)
     * @see java.lang.Object#hashCode()
     */
    public int hashCode()
    {
        final int PRIME = 31;
        int result = 1;
        result = PRIME * result + ((name == null) ? 0 : name.hashCode());
        result = PRIME * result + ((pkg == null) ? 0 : pkg.hashCode());
        return result;
    }

    /* (non-Javadoc)
     * @see java.lang.Object#equals(java.lang.Object)
     */
    public boolean equals(Object obj)
    {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        final MetaDataBoInfo other = (MetaDataBoInfo) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (pkg == null) {
            if (other.pkg != null)
                return false;
        } else if (!pkg.equals(other.pkg))
            return false;
        return true;
    }
}
