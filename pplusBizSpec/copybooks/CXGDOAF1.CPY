000100*& DOS 01
000200*01  ADVANCE-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTIOAF1                           * PP0810
001100*                                                                *
001200*=================================================================
001300     02  NUMBER-OF-OCCURRENCES       PIC 999.
001400     02  ADVANCE-AREA OCCURS  700 TIMES.
001500         03  ADVANCE-REC.            COPY CIUAOAF1 SUPPRESS.
001600         03  HIERARCHY-LEVEL         PIC 9(02).
			   03  HIERARCHY-LEVEL-R       REDEFINES
			       HIERARCHY-LEVEL         PIC X(02).
001700         03  AGENT-NAME              PIC X(60).
001800         03  WRITING-AGENT-NAME      PIC X(60).
