000100*& DOS 01
000200*01  MPAYFREQ-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTIOPF1                           * PP0810
001100*                                                                *
001200*=================================================================
001300   03  NUMBER-OF-OCCURRENCES     PIC 99.
001400   03  MPAYFREQ-INQ-RETURN-REC   OCCURS 99 TIMES.
001500                                 COPY CIUAOPF1 SUPPRESS.
