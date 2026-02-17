000100*&DOS 01
000200*01  AGTDEMO-BUILD-COMM-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  -------------------------------------------
000800*        Z001477  03/2004    INITIAL DEVELOPMENT                 *
000900* XG0520         2005  ADDED AGENCY NAME AND ADDRESS             *
001000* XG0710 CT07962 2007  ADDED AGENT STATUS                        *
      * 85679    SHK   09/18/2008  ADD CUST SERVICE FIELDS             *   85679
      * 104698   SHK   09/20/2010  INSTALL BASE SYSTEM 09.1.0          *  104698
001100*=================================================================
001200      05  LINK-INPUT-AREA.
001300          10  WS-COMPANY-CODE               PIC X(03).
001400          10  WS-AGENT-ID                   PIC X(10).
001500
001600      05  LINK-OUTPUT-AREA.
001700          10  WS-PERSON.
001800              15  WS-FIRST-NAME             PIC X(25).
001900              15  WS-LAST-NAME              PIC X(35).
002000              15  WS-MIDDLE-NAME            PIC X(25).
002100              15  WS-NAME-PREFIX            PIC X(10).
002200              15  WS-NAME-SUFFIX            PIC X(10).
002300              15  WS-CORPORATE-NAME         PIC X(80).
002400              15  WS-SEX-CODE               PIC X(1).
002500          10  WS-ADDRESS.
002600              15  WS-ADDRESS-TYPE           PIC 9(4).
002700              15  WS-REFER-ADDRESS-ID       PIC X(10).
002800              15  WS-ADDRESS-LINE-1         PIC X(35).
002900              15  WS-ADDRESS-LINE-2         PIC X(35).
003000              15  WS-ADDRESS-LINE-3         PIC X(35).
003100              15  WS-ADDRESS-LINE-4         PIC X(35).
003200              15  WS-ADDRESS-LINE-5         PIC X(35).
003300              15  WS-CITY-STATE REDEFINES WS-ADDRESS-LINE-5.
003400                  20  WS-CITY-ADDRESS       PIC X(30).
003500                  20  WS-STATE-ADDRESS      PIC X(5).
003600              15  WS-ZIP-POSTAL-CODE        PIC X(15).
003700              15  WS-COUNTRY-CODE           PIC X(2).
003800*             15  WS-EFFECTIVE-DATE         PIC X(10).             PP0810
                    15  WS-EFFECTIVE-DATE         PIC X(8).              PP0810
      *** SHK *** 09/20/2010 ************************ START ***********   104698
                    15  WS-EFFECTIVE-FILLER       PIC X(2).               104698
003900*         10  WS-AGENT-STATUS               PIC X(1).               104698
      *** SHK *** 09/20/2010 ************************ END   ***********   104698
004000          10  WS-PHONE.
004100              15  WS-PHONE-TYPE             PIC X(2).
004200              15  WS-PHONE-NUMBER           PIC X(50).
004300          10  WS-EMAIL-ADDRESS              PIC X(50).
004400          10  WS-RELATION.
004500              15  WS-ROLE-CODE              PIC X(2).
004600          10  WS-AGENCY-NUMBER              PIC X(6).
004700          10  WS-AGENCY-NAME                PIC X(80).
004800          10  WS-AGENCY-ADDRESS.
004900              15  WS-AGCY-ADDRESS-LINE-1    PIC X(35).
005000              15  WS-AGCY-ADDRESS-LINE-2    PIC X(35).
005100              15  WS-AGCY-ADDRESS-LINE-3    PIC X(35).
005200              15  WS-AGCY-ADDRESS-LINE-4    PIC X(35).
005300              15  WS-AGCY-ADDRESS-LINE-5    PIC X(35).
005400              15  WS-AGCY-CITY-STATE REDEFINES
005500                                     WS-AGCY-ADDRESS-LINE-5.
005600                  20  WS-AGCY-CITY-CODE     PIC X(30).
005700                  20  WS-AGCY-STATE-CODE    PIC X(3).
005800                  20  FILLER                PIC X(2).
005900              15  WS-AGCY-ZIP-POSTAL-CODE   PIC X(15).
006000              15  WS-AGCY-COUNTRY-CODE      PIC X(2).
      *** SHK *** 09/18/2008 ************************ START ***********    85679
                10  WS-FAX-NUMBER                 PIC X(50).               85679
                10  WS-AGENT-STATUS               PIC X.                   85679
                10  WS-BIRTH-DATE.                                         85679
                    15  WS-BIRTH-YYYY             PIC 9(4).                85679
                    15  WS-BIRTH-MM               PIC 99.                  85679
                    15  WS-BIRTH-DD               PIC 99.                  85679
                10  WS-TAX-NUMBER                 PIC X(15).               85679
                10  WS-TAX-SUFFIX                 PIC X.                   85679
                10  WS-CORP-TAX-NUMBER            PIC X(15).               85679
                10  WS-CORP-TAX-SUFFIX            PIC X.                   85679
      *** SHK *** 09/18/2008 ************************ END   ***********    85679
