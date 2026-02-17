000100*& DOS 01
000200*01  MPR-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTIOAPM                           * PP0810
      * SPR7444 Z001923 09/07 COMPANY CODE IS TO BE PASSED FROM FE FOR * SPR7444
      *                       MPR UPDATE PROCESS                       * SPR7444
      * ENH905  Z001923 04/09 PAY NAME CODE MOVED AT MPR LEVEL         * ENH905
001100*                                                                *
      * 67818    SHK   2007  ADD NATION PRODUCER NUMBER AND ENTITY ID  *   67818
001200*=================================================================
001300     05 MASTER-AGENT-ID       PIC X(10).
001400     05 MASTER-COMPANY-CODE   PIC X(3).
001500     05 TAX-NUMBER            PIC X(15).
001600     05 TAX-SUFFIX            PIC X.
001700     05 AGENT-NAME.
001800         10 LAST-NAME         PIC X(35).
001900         10 FIRST-NAME        PIC X(25).
002000         10 NAME-PREFIX       PIC X(10).
002100         10 NAME-SUFFIX       PIC X(10).
002200     05 MIDDLE-NAME           PIC X(25).
002300     05 SEX-CODE              PIC X.
002400     05 BIRTH-DATE            PIC 9(8).
002500     05 CORPORATE-NAME        PIC X(80).
002600     05 USER-AREA-1           PIC X(60).
002700     05 CORP-TAX-ID.
002800         10 CORPTAXNUM        PIC X(15).
002900         10 CORP-TAX-SUF      PIC X.
003000     05 TERM-ALERT            PIC X.
003100     05 AGENT-APR-COUNT       PIC 99.
003200     05 LAST-CHG-OPERATOR     PIC X(8).
003300     05 LAST-CHANGE-DATE      PIC 9(8).
003400     05 OVER-CTR-NUMBER       PIC X(10).
003500     05 TIME-STAMP            PIC X(26).
003600     05 NATIONAL-PROD-NO      PIC X(10).
           05 COMPANY-CODE          PIC X(3).                            SPR7444
           05 PAY-NAME-CODE         PIC X(1).                            ENH905
              88  MPR-PAY-INDIVIDUAL-NAME      VALUE 'I'.                ENH905
              88  MPR-PAY-CORPORATE-NAME       VALUE 'C'.                ENH905
              88  MPR-PAY-NON-INCORP-ENTITY-NAME                         ENH905
                                               VALUE 'N'.                ENH905
      *** SHK *** 06/26/2007 ************************ START ***********    67818
           05  NATIONAL-PRODUCER-NUMBER         PIC X(15).                 67818
           05  ENTITY-ID                        PIC X(15).                 67818
      *** SHK *** 06/26/2007 ************************ END   ***********    67818
