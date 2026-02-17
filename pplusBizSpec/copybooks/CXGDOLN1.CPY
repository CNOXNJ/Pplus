      *& DOS 01
      *01  LIC-NUM-UPDATE-COMM-AREA.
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
           02  LK-COMPANY-CODE              PIC X(3).
           02  LK-AGENT-ID                  PIC X(10).
           02  LK-STATE-CODE                PIC X(3).
               88  NASD-NATIONAL-LICENSE    VALUES 'US '.
           02  LK-LICENSE-TYPE              PIC X.
               88  FIRM-LICENSE             VALUE 'F'.
               88  INDIVIDUAL-LICENSE       VALUE 'I'.
               88  SUBSIDIARY-LICENSE       VALUE 'S'.
               88  NASD-LICENSE             VALUE 'N'.
           02  LK-STAT-COMPANY-CODE         PIC X(3).
           02  LK-CURRENT-LICENSE-NUMBER    PIC X(15).
           02  LK-NEW-LICENSE-NUMBER        PIC X(15).
           02  LK-USER-ID                   PIC X(08).
           02  ERROR-COUNT                  PIC S9(9) COMP.
           02  SUCCESS-COUNT                PIC S9(9) COMP.
           02  RETURN-STATUS                PIC X(08).
               88  SUCCESSFUL               VALUE '        '.
               88  OPEN-FAILURE             VALUE 'OPENFAIL'.
               88  SELECT-FAILURE           VALUE 'SELFAIL'.
               88  UPDATE-FAILURE           VALUE 'UPDTFAIL'.
               88  PROCESS-FAILURE          VALUE 'FAILURE '.
           02  RETURN-SQLCODE               PIC S9(9) COMP.
           02  RETURN-ERROR-CODE            PIC X(4).                   