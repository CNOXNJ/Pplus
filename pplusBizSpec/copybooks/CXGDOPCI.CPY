000100*& DOS 01
000200*01 PCR-INQ-RETURN-AREA.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
000900*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
001000*                       MODULE OTIOPCR                           * PP0810
001100*================================================================*
001200   03 POLICY-COMMISSION-RECORD.   COPY CIUAOPC1 SUPPRESS.
001300      05  TRX-PENDING-IND         PIC X.
