000100*& DOS 01
000200*01  REVERR-INDEX-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  -------------------------------------------
000800*                                                                *
000900* V-C547     07/28/04  Z000955 MORE/PREV FUNCTIONALITY ON ERROR  * V-C547
001000*                              EVENTS PAGE.                      * V-C547
001100* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
001200*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001300*                       MODULE OTXOIRE                           * PP0810
      * 93563  07/24/2009 SHK         ADD COV QUAL TO REVOLVING ERROR  *   93563
      * 104698 10/08/2010 SHK         ADD DEL FLAG TO REVOLVING ERROR  *  104698
001400*=================================================================
001500   03  REVERR-HEADER.
001600         05 NUMBER-OF-OCCURRENCES       PIC 999.
001700         05  MORE-OCCURS-INDICATOR       PIC X.
001800             88  MORE-OCCURRENCES-EXIST  VALUE 'Y'.
001900             88  NO-MORE-OCCURRENCES-EXIST VALUE 'N'.
002000         05  PREV-OCCURS-INDICATOR       PIC X.
002100             88  PREV-OCCURRENCES-EXIST  VALUE 'Y'.
002200             88  NO-PREV-OCCURRENCES-EXIST VALUE 'N'.
002300         05  NEXT-KEY                    PIC X(100).
002400         05  PREV-KEY                    PIC X(100).
002500*  03  REVERR-INDEX-LINE OCCURS 100 TIMES.                         V-C547
002600   03  REVERR-INDEX-LINE OCCURS 999 TIMES.                         V-C547
002700         10  COMPANY-CODE           PIC X(03).
002800         10  POLICY-NUMBER          PIC X(15).
002900         10  AGENT-ID               PIC X(10).
003000         10  AGENT-PROFILE          PIC X(3).
003100         10  TRX-CODE               PIC X(04).
003200         10  EFF-DATE               PIC 9(08).
003300         10  ERROR-CODE             PIC X(4).
003400         10  ORIGINATOR-CODE        PIC X(08).
003500         10  DELETED-REVISED-IND    PIC X(01).
003600         10  REVERSAL-CODE          PIC X.
003700         10  TRX-AMOUNT             PIC S9(9)V99 COMP-3.
003800         10  PROCESS-DATE           PIC 9(8).
003900         10  LAST-NAME              PIC X(35).
004000         10  SYSTEM-SOURCE-CODE     PIC XX.
004100         10  COVERAGE-SEQ-NUM       PIC XX.
004200         10  TIME-PROCESSED         PIC 9(7).
004300         10  DATE-PROCESSED         PIC 9(7).
004400         10  GROUP-PROCESS-IND      PIC X.
      *** SHK *** 07/24/2009 ************************ START ***********    93563
               10  COVERAGE-QUALIFIER     PIC X(40).                       93563
      *** SHK *** 07/24/2009 ************************ END   ***********    93563
      *** SHK *** 10/08/2010 ************************ START ***********   104698
               10  DELETE-FLAG            PIC X.                          104698
      *** SHK *** 10/08/2010 ************************ END   ***********   104698
