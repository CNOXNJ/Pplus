000100*& DOS 01
000200*01  ACRTEMPL-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTIOTL1                           * PP0810
001100*                                                                *
001200*=================================================================
001300   02  NUMBER-OF-OCCURRENCES             PIC 99.
001400   02  ACR-DATA OCCURS 50 TIMES.
001500       03  HIERARCHY-INDEX-DATA.
001600           05  COMM-HIER-DATA.
001700               10 COMPANY-CDE           PIC X(3).
001800               10 AGNT-ID               PIC X(10).
001900               10 AGNT-PROFILE          PIC X(03).
002000               10 COMP-EFF-DATE          PIC 9(08).
002100               10 SUPERIOR-AGENT-ID      PIC X(10).
002200               10 SUPERIOR-AGENT-PROFILE PIC X(03).
002300               10 LST-CHNGE-OPERATOR   PIC X(08).
002400               10 LST-CHNGE-DATE       PIC 9(08).
002500       03  ACRS.                         COPY CIUAOAC1 SUPPRESS.
