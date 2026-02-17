000100*& DOS 01
000200*01  ACR-ADD-RECORD-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTXOCA1                           * PP0810
001100*                                                                *
      * 104698    09/27/2010  SHK    INSTALL BASE SYSTEM 09.1.0        *  104698
001200*=================================================================
001300   02  COMMISSION-HIER-INDEX.
001400     05  COMMISSION-HIER-DATA.
001500         10  COMPANY-CODE                       PIC X(03).
001600         10  AGENT-NUMBER.
001700             15  AGENT-ID                       PIC X(10).
001800             15  AGENT-PROFILE                  PIC X(03).
001900         10  COMP-EFF-DATE                      PIC 9(08).
002000         10  PRIMARY-DATA.
002100             15  SUPERIOR-AGENT-NUMBER.
002200                 20  SUPERIOR-AGENT-ID          PIC X(10).
002300                 20  SUPERIOR-AGENT-PROFILE     PIC X(03).
002400         10  LAST-CHANGE-OPERATOR               PIC X(08).
002500         10  LAST-CHANGE-DATE                   PIC 9(08).
002600   02  REPLACE-IND                              PIC X(01).
002700   02  AGENT-COMMISSION.
002800                                 COPY CIUAOAC1  SUPPRESS.
002900*  02  ACR-TIME-STAMP-X REDEFINES AGENT-COMMISSION.                ENH669
003000*      05  FILLER                               PIC X(234).        ENH669
003100*      05  TIME-STAMP-26                        PIC X(26).         ENH669
003200*      05  TIME-STAMP-SUFFIX                    PIC X(01).         ENH669
003300*      05  FILLER                               PIC X(339).        ENH669
      *** SHK *** 09/27/2010 ************************ START ***********   104698
         02  C763-OVERIDE-IND                         PIC X.              104698
      *** SHK *** 09/27/2010 ************************ END   ***********   104698
003400   02  NEW-TERMINATION-DATE.
003500       10  NEW-TERM-YYYY                        PIC 9(04).
003600       10  NEW-TERM-MM                          PIC 9(02).
003700       10  NEW-TERM-DD                          PIC 9(02).
