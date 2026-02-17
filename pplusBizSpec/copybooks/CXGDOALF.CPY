000100*& DOS 01
000200*01  ALFA-INDEX-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  -------------------------------------------
000800*                                                                *
000900* ENH-T0075 11/13 Z000955 CHANGES DONE TO ACCOMODATE             *
001000*                         "MORE/PREVIOUS" BUTTON FUNCTIONALITY   *
001100* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
001200*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001300*                       MODULE OTIOALF                           * PP0810
001400*=================================================================
001500   02  ALFA-HEADER.
001600       05  NUMBER-OF-OCCURRENCES         PIC 999.
001700       05  MORE-OCCURS-INDICATOR         PIC X.
001800           88  MORE-OCCURRENCES-EXIST    VALUE 'Y'.
001900           88  NO-MORE-OCCURRENCES-EXIST VALUE 'N'.
002000       05  PREV-OCCURS-INDICATOR         PIC X.
002100           88  PREV-OCCURRENCES-EXIST    VALUE 'Y'.
002200           88  NO-PREV-OCCURRENCES-EXIST VALUE 'N'.
002300       05  NEXT-KEY                      PIC X(100).
002400       05  PREV-KEY                      PIC X(100).
002500*******ENH-T0075***********Z000955***********STARTS***************
002600*  02  SEARCH-RETURN OCCURS 950 TIMES.
002700   02  SEARCH-RETURN OCCURS 300 TIMES.
002800*******ENH-T0075***********Z000955***********ENDS*****************
002900       05 CORPORATE-NAME             PIC X(80).
003000       05 LAST-NAME                  PIC X(35).
003100       05 FIRST-NAME                 PIC X(25).
003200       05 NAME-PREFIX                PIC X(10).
003300       05 NAME-SUFFIX                PIC X(10).
003400       05 AGENT-ID                   PIC X(10).
003500       05 OFFICE-ID                  PIC X(06).
003600       05 RECORD-TYPE                PIC X(01).
003700       05 COMPANY-CODE               PIC X(03).
003800       05 TAX-NUMBER                 PIC X(15).
003900       05 TAX-SUFFIX                 PIC X(1).
004000       05 CORP-TAX-NUMBER            PIC X(15).
004100       05 CORP-TAX-SUFFIX            PIC X(1).
004200       05 CITY                       PIC X(40).
