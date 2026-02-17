000100*& DOS 01
000200*01  ADDRESS-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTIOADM                           * PP0810
001100*                                                                *
      * 104698    09/27/2010  SHK    INSTALL BASE SYSTEM 09.1.0        *  104698
001200*=================================================================
001300     03  NUMBER-OF-OCCURRENCES       PIC 999.
001400     03  AGENT-ADDRESS OCCURS 100 TIMES.
001500         05 COMPANY-CODE      PIC X(3).
001600         05 ADDRESS-ID        PIC X(10).
001700         05 RECORD-TYPE       PIC 9(2).
001800         05 ADDRESS-TYPE      PIC 9(2).
               05 ADDRESS-TYPE-R REDEFINES ADDRESS-TYPE PIC X(2).
001900         05 PHYSICAL-REF-IND  PIC X.
002000         05 ADDRESS-LINE-1    PIC X(35).
002100         05 ADDRESS-LINE-2    PIC X(35).
002200         05 ADDRESS-LINE-3    PIC X(35).
002300         05 ADDRESS-LINE-4    PIC X(35).
002400         05 CITY-CODE         PIC X(30).
002500         05 STATE-CODE        PIC X(3).
002600         05 FILLER            PIC X(2).
002700         05 ZIP-POSTAL-CODE.
002800            10 ZIP-PREFIX     PIC X(5).
002900            10 ZIP-SUFFIX     PIC X(4).
003000         05 FILLER            PIC X(6).
003100         05 COUNTRY-CODE      PIC X(2).
003200         05 EFFECTIVE-DATE    PIC 9(8).
003300         05 LAST-CHG-OPERATOR PIC X(8).
003400         05 LAST-CHANGE-DATE  PIC 9(8).
003500         05 REFER-ADDRESS-ID  PIC X(10).
003600         05 REFER-RECORD-TYPE PIC 9(2).
			   05 REFER-RECORD-TYPE-R REDEFINES 
			      REFER-RECORD-TYPE PIC X(2).
003700         05 TIME-STAMP        PIC X(26).                           ENH1.5
      *** SHK *** 09/27/2010 ************************ START ***********   104698
               05 DO-NOT-MAIL       PIC X.                                104698
      *** SHK *** 09/27/2010 ************************ END   ***********   104698
