000100*& DOS 01
000200*01  ACR-INDEX-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  -------------------------------------------
000800*                                                                *
000900* V-C344 9/3/03   8422 1.5  INCREASE MULTIPLE ACR OCCURANCES     * REL1.5
001000* V-C600  Z000955 07/02/04 ADD MORE BUTTON TO ACR FETCH          * V-C600
001100* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
001200*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001300*                       MODULE OTIOACR                           * PP0810
001400*=================================================================
001500   02  ACR-HEADER.
001600     03  NUMBER-OF-OCCURRENCES       PIC 999.
001700     03  MORE-OCCURS-INDICATOR       PIC X.
001800         88  MORE-OCCURRENCES-EXIST  VALUE 'Y'.
001900         88  NO-MORE-OCCURRENCES-EXIST VALUE 'N'.
002000     03  PREV-OCCURS-INDICATOR       PIC X.
002100         88  PREV-OCCURRENCES-EXIST  VALUE 'Y'.
002200         88  NO-PREV-OCCURRENCES-EXIST VALUE 'N'.
002300     03  NEXT-KEY                    PIC X(100).
002400     03  PREV-KEY                    PIC X(100).
002500   02  ACR-AREA OCCURS 50 TIMES.                                   V-C600
002600     03  HIERARCHY-INDEX-DATA.
002700     05  COMM-HIER-DATA.
002800         10 COMPANY-CDE           PIC X(3).
002900         10 AGNT-ID               PIC X(10).
003000         10 AGNT-PROFILE          PIC X(03).
003100         10 COMP-EFF-DATE         PIC 9(08).
003200         10 SUPERIOR-AGENT-ID     PIC X(10).
003300         10 SUPERIOR-AGENT-PROFILE PIC X(03).
003400         10 LST-CHNGE-OPERATOR    PIC X(08).
003500         10 LST-CHNGE-DATE        PIC 9(08).
003600     03  AGENT-COMM-DATA.       COPY CIUAOAC1 SUPPRESS.
