      *& DOS 01
      *01  DIST-TBL-VAL-COMM-AREA.
      *================================================================*
      *               E + S   M O D I F I C A T I O N S                *
      *=================================================================
      *  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
      * -------- ----- ----  -------------------------------------------
      *                                                                *
      *=================================================================
      * SPR #  DATE       ID    RLSE  DESCRIPTION                      *               
      * ------ -------- ------  ----  ---------------------------------*               
      *                                                                *               
      *================================================================*
032100     02  INPUT-COMPANY-CODE               PIC X(3).
032200     02  INPUT-AGENT-ID                   PIC X(10).
032300     02  INPUT-TABLE-ID                   PIC X(3).
032400     02  INPUT-TERMINATION-DATE           PIC X(10).
032500     02  RETURN-VALIDATION-STATUS-IND     PIC X.
032600         88  VALIDATION-SUCCESSFUL        VALUE 'Y'.
032700         88  VALIDATION-UNSUCESSFUL       VALUE 'N'.
032800         88  ERROR-HAS-OCCURRED           VALUE 'N'.
032900     02  RETURN-AUTH-REQUIRED-IND         PIC X.
033000         88  AUTHORIZATION-REQUIRED       VALUE 'Y'.
033100         88  AUTHORIZATION-NOT-REQUIRED   VALUE 'N'.
033200     02  RETURN-ERROR-AREA.
033300         05  RETURN-ERROR-AREA-LEN        PIC S9(4) COMP.
033400         05  RETURN-ERROR-AREA-TEXT       PIC X(632).
033500         SKIP1