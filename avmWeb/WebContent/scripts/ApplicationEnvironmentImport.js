function confirmImport()
{
	var isTargetBaseEnvironment = getById("isTargetBaseEnvironment").value;
	
	if (isTargetBaseEnvironment == "Y") 
        return confirm("Are you sure you want to replace the Allowable Values for the Base Environment of this Application?")
    else
		return true;
}
