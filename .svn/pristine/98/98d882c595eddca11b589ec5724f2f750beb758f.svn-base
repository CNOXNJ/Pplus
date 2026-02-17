000100*& DOS 01
000200*01  ACR-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTIOAC1                           * PP0810
001100*                                                                *
001200*=================================================================
001300     03  HIERARCHY-INDEX-DATA.
001400         10 COMPANY-CODE          PIC X(3).
001500         10 AGENT-ID              PIC X(10).
001600         10 AGENT-PROFILE         PIC X(03).
001700         10 COMP-EFF-DATE         PIC 9(08).
001800         10 SUPERIOR-AGENT-ID     PIC X(10).
001900         10 SUPERIOR-AGENT-PROFILE PIC X(03).
002000         10 LAST-CHANGE-OPERATOR  PIC X(08).
002100         10 LAST-CHANGE-DATE      PIC 9(08).
002200         10 REPLACEMENT-IND       PIC X.                           ENH669
002300     03  AGENT-COMM-DATA.        COPY CIUAOAC1 SUPPRESS.
