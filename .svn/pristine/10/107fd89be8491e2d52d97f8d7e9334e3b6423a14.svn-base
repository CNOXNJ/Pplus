000100*& DOS 01
000200*01  DATACOL-INDEX-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  -------------------------------------------
000800*SPR#V-C547 2004  Z000955 MORE/PREV FUNCTIONALITY IN PENDING PAGE*
000900* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
001000*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001100*                       MODULE OTXODA1                           * PP0810
      * 121786   SHK 09/26/2011 ADD TRX AMOUNT AND COV NUMBER          *  121786
001200*=================================================================
001300   03 DC-HEADER.                                                   PP0810
001400       05  NUMBER-OF-OCCURRENCES          PIC 999.                 PP0810
001500       05  MORE-OCCURS-INDICATOR         PIC X.                    PP0810
001600           88  MORE-OCCURRENCES-EXIST    VALUE 'Y'.                PP0810
001700           88  NO-MORE-OCCURRENCES-EXIST VALUE 'N'.                PP0810
001800       05  PREV-OCCURS-INDICATOR         PIC X.                    PP0810
001900           88  PREV-OCCURRENCES-EXIST    VALUE 'Y'.                PP0810
002000           88  NO-PREV-OCCURRENCES-EXIST VALUE 'N'.                PP0810
002100       05  NEXT-KEY                      PIC X(100).               PP0810
002200       05  PREV-KEY                      PIC X(100).               PP0810
002300***********SPR#V-C547***********07/26/2004*****Z000955***START****
002400*  03  DC-INDEX-LINE OCCURS 500 TIMES.
002500   03  DC-INDEX-LINE OCCURS 999 TIMES.
002600***********SPR#V-C547***********07/26/2004*****Z000955***END******
002700       05  COMPANY-CODE            PIC X(03).
002800       05  POLICY-NUMBER           PIC X(15).
002900       05  AGENT-ID                PIC X(10).
003000       05  AGENT-PROFILE           PIC X(03).
003100       05  TRX-CODE                PIC X(04).
003200       05  EFFECTIVE-DATE          PIC X(08).
003300       05  SYSTEM-SOURCE-CODE      PIC X(02).
003400       05  ONLINE-DATE-TIME-STAMP.
003500           10 DATE-PROCESSED       PIC 9(7)  COMP-3.
003600           10 TIME-PROCESSED       PIC 9(7)  COMP-3.
003700       05  GROUP-PROC-IND          PIC X(01).
003800       05  ORIGINATOR-CODE         PIC X(08).
003900       05  DELETED-REVISED-IND     PIC X(01).
      *** SHK *** 09/26/2011 ************************ START ***********   121786
             05  TRX-AMOUNT              PIC S9(9)V99 COMP-3.             121786
             05  COVERAGE-SEQUENCE-NO    PIC XX.                          121786
      *** SHK *** 09/26/2011 ************************ END   ***********   121786
