000100*& DOS 01
000200*01  AGTHIER-INQ-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTIOCHR                           * PP0810
001100*                                                                *
001200*=================================================================
001300     05 EDIT-AGENT-ID               PIC X(10).
001400     05 EDIT-AGENT-PROFILE          PIC X(03).
001500     05 EDIT-AGENT-LEVEL            PIC 99.
001600     05 EDIT-CONTRACT-TYPE          PIC X(06).
