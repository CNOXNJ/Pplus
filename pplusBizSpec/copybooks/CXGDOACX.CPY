000100*& DOS 01
000200*01  ACRTEMPL-ADD-RECORD-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTXOACT                           * PP0810
001100*                                                                *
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
002700   02  ACR-TEMPLATE.
002800                                     COPY CIUAOAC1  SUPPRESS.
